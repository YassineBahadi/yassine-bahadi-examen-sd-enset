import { HttpInterceptorFn } from '@angular/common/http';
import { from, switchMap } from 'rxjs';
import keycloak from './keycloak';

export const authInterceptor: HttpInterceptorFn = (req, next) => {

  return from(keycloak.updateToken(30)).pipe(
    switchMap(() => next(req.clone({
      setHeaders: {
        Authorization: `Bearer ${keycloak.token}`
      }
    })))
  );
};
