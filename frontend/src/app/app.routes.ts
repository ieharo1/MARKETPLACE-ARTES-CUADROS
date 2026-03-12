import { Routes } from '@angular/router';

export const routes: Routes = [
  { path: '', redirectTo: 'dashboard', pathMatch: 'full' },
  { path: 'dashboard', loadComponent: () => import('./pages/dashboard.page').then(m => m.DashboardPage) },
  { path: 'login', loadComponent: () => import('./pages/login.page').then(m => m.LoginPage) },
  { path: 'artista', loadComponent: () => import('./pages/artista.page').then(m => m.ArtistaPage) },
  { path: 'obra', loadComponent: () => import('./pages/obra.page').then(m => m.ObraPage) },
  { path: 'categoria', loadComponent: () => import('./pages/categoria.page').then(m => m.CategoriaPage) },
  { path: 'cliente', loadComponent: () => import('./pages/cliente.page').then(m => m.ClientePage) },
  { path: 'venta', loadComponent: () => import('./pages/venta.page').then(m => m.VentaPage) },
  { path: 'venta_detalle', loadComponent: () => import('./pages/venta_detalle.page').then(m => m.VentaDetallePage) },
  { path: 'usuario', loadComponent: () => import('./pages/usuario.page').then(m => m.UsuarioPage) },
  { path: '**', redirectTo: 'dashboard' }
];
