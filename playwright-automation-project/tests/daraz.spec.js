import { test, expect } from '@playwright/test';
import { DarazPage } from '../pages/DarazPage.js';

test('search electronics, filter products, and inspect product details', async ({ page }) => {
  const daraz = new DarazPage(page);
  const response = await daraz.open();
  expect(response?.ok(), 'Daraz homepage should respond successfully').toBeTruthy();
  await expect(page).toHaveTitle(/Daraz/i);

  await daraz.searchFor('electronics');
  await expect(page).toHaveURL(/catalog\/.*q=electronics/i);
  await expect(page.getByText(/items found for/i)).toBeVisible();

  const selectedBrand = await daraz.applyBrandFilter();
  expect(selectedBrand, 'A brand filter should be selected').toBeTruthy();
  await expect(daraz.brandChecks.first()).toBeChecked();

  await daraz.applyPriceRange(500, 5000);
  await expect(daraz.minPrice).toHaveValue('500');
  await expect(daraz.maxPrice).toHaveValue('5000');

  const count = await daraz.productCount();
  expect(count, 'At least one product card should be displayed').toBeGreaterThan(0);

  const productTitle = await daraz.openFirstProduct();
  expect(productTitle).not.toBe('');
  await expect(page).toHaveURL(/\/products\//);
  await expect(page.locator('h1').first()).toBeVisible();

  const freeShipping = await daraz.freeShippingVisible();
  test.info().annotations.push({ type: 'free-shipping', description: freeShipping ? 'Visible on selected product' : 'Not offered/displayed for selected product' });
  if (freeShipping) await expect(page.getByText(/free shipping/i).first()).toBeVisible();
});
