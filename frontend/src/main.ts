import { bootstrapApplication } from '@angular/platform-browser';
import { appConfig } from './app/app.config';
import keycloak from './app/keycloak';
import {AppComponent} from './app/app';
keycloak.init({
  onLoad: 'login-required',
  pkceMethod: 'S256',
  checkLoginIframe: false
}).then(() => {
  bootstrapApplication(AppComponent, appConfig);
});
