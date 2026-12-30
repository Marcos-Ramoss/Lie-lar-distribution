import { Routes } from '@angular/router';
import { PublicLayoutComponent } from './layouts/public-layout/public-layout.component';

export const routes: Routes = [
  {
    path: '',
    component: PublicLayoutComponent,
    children: [
      {
        path: '',
        loadComponent: () =>
          import('./modules/home/pages/home-page/home-page.component').then(
            (m) => m.HomePageComponent
          )
      }
    ]
  },
  {
    path: '**',
    redirectTo: ''
  }
];
