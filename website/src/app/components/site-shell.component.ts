import { Component, signal } from '@angular/core';
import { RouterLink, RouterLinkActive } from '@angular/router';

export const BUDGET_RELEASES_URL = 'https://github.com/sagarxettri000/Budget/releases';
export const BUDGET_APK_DOWNLOAD_URL = 'https://github.com/sagarxettri000/Budget/releases/latest/download/Budget.apk';

@Component({
  selector: 'budget-site-header',
  standalone: true,
  imports: [RouterLink, RouterLinkActive],
  template: `
    <a class="skip-link" href="#main-content">Skip to content</a>
    <header class="site-header" (keydown.escape)="onEscape($event, menuButton)">
      <div class="header-inner">
        <a class="brand-lockup" routerLink="/" (click)="closeMenu()" aria-label="Budget home">
          <img src="/assets/budget-logo.png" alt="" width="36" height="36">
          <span>Budget</span>
        </a>
        <button #menuButton class="menu-toggle" type="button" [attr.aria-expanded]="menuOpen()" aria-controls="main-nav" (click)="toggleMenu()">
          {{ menuOpen() ? 'Close menu' : 'Menu' }}
        </button>
        <nav id="main-nav" [class.mobile-menu-open]="menuOpen()" aria-label="Main navigation">
          <a routerLink="/" fragment="the-app" (click)="closeMenu()">The app</a>
          <a routerLink="/" fragment="offline-first" (click)="closeMenu()">Offline first</a>
          <a class="nav-report" routerLink="/analysis" routerLinkActive="nav-active" ariaCurrentWhenActive="page" (click)="closeMenu()">Report workspace</a>
          <a class="nav-download" [href]="apkDownloadUrl" (click)="closeMenu()">Download APK</a>
        </nav>
      </div>
    </header>
  `,
})
export class SiteHeaderComponent {
  readonly apkDownloadUrl = BUDGET_APK_DOWNLOAD_URL;
  readonly menuOpen = signal(false);

  toggleMenu(): void {
    this.menuOpen.update((open) => !open);
  }

  closeMenu(): void {
    this.menuOpen.set(false);
  }

  onEscape(event: Event, button: HTMLButtonElement): void {
    if (!this.menuOpen()) return;
    event.preventDefault();
    this.closeMenu();
    button.focus();
  }
}

@Component({
  selector: 'budget-site-footer',
  standalone: true,
  imports: [RouterLink],
  template: `
    <footer class="site-footer">
      <div class="footer-inner">
        <a class="brand-lockup footer-brand" routerLink="/" aria-label="Budget home">
          <img src="/assets/budget-logo.png" alt="" width="36" height="36">
          <span>Budget</span>
        </a>
        <nav aria-label="Legal and project links">
          <a [href]="apkDownloadUrl">Download APK</a>
          <a [href]="releasesUrl">All releases</a>
          <a routerLink="/" fragment="faq">FAQs</a>
          <a routerLink="/terms">Website terms</a>
          <a routerLink="/privacy">Website privacy</a>
          <a href="https://github.com/sagarxettri000/Budget">Source on GitHub</a>
        </nav>
        <div class="footer-note">
          <span>© 2026 Budget contributors</span>
          <span>Based on <a href="https://github.com/NyotaFoundry/Mizani">Mizani</a> by Nyota Foundry</span>
        </div>
      </div>
    </footer>
  `,
})
export class SiteFooterComponent {
  readonly apkDownloadUrl = BUDGET_APK_DOWNLOAD_URL;
  readonly releasesUrl = BUDGET_RELEASES_URL;
}
