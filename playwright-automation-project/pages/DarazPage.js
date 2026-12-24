export class DarazPage {
  constructor(page) {
    this.page = page;
    this.search = page.locator('#q');
    this.brandChecks = page.locator('input[type="checkbox"][businesstype="brand"]');
    this.minPrice = page.getByPlaceholder('Min', { exact: true });
    this.maxPrice = page.getByPlaceholder('Max', { exact: true });
    this.priceApply = page.locator('input[placeholder="Min"]').locator('xpath=..').locator('button');
    this.productLinks = page.locator('a[href*="/products/"]');
  }

  async open() {
    const response = await this.page.goto('/', { waitUntil: 'domcontentloaded' });
    await this.search.waitFor({ state: 'visible' });
    return response;
  }

  async searchFor(term) {
    await this.search.fill(term);
    await this.search.press('Enter');
    await this.page.waitForURL(/\/catalog\//, { timeout: 30000 });
    await this.productLinks.first().waitFor({ state: 'visible' });
  }

  async applyBrandFilter() {
    const count = await this.brandChecks.count();
    if (!count) throw new Error('Daraz did not render a brand filter checkbox.');
    const brand = this.brandChecks.first();
    const name = await brand.getAttribute('businessvalue');
    await brand.check();
    await this.page.waitForTimeout(1200);
    return name;
  }

  async applyPriceRange(min, max) {
    await this.minPrice.fill(String(min));
    await this.maxPrice.fill(String(max));
    await this.priceApply.click();
    await this.page.waitForTimeout(1200);
  }

  async productCount() {
    return this.productLinks.count();
  }

  async openFirstProduct() {
    const product = this.productLinks.first();
    const title = ((await product.innerText()) || await product.getAttribute('title') || await product.locator('img').first().getAttribute('alt') || '').trim();
    await product.click();
    await this.page.waitForURL(/\/products\//, { timeout: 30000 });
    return title;
  }

  async freeShippingVisible() {
    const label = this.page.getByText(/free shipping/i).first();
    return label.isVisible().catch(() => false);
  }
}
