import { bootstrapApplication } from '@angular/platform-browser';
import { appConfig } from './app/app.config';
import { AppComponent } from './app/app.component';

bootstrapApplication(AppComponent, appConfig).catch(() => {
  const root = document.querySelector('budget-root');
  if (root) {
    root.textContent = 'Budget could not open this page. Refresh to try again.';
  }
});
