import { Routes } from '@angular/router';

import { ForbiddenComponent } from './forbidden/forbidden.component';
import { UserProfileComponent } from './user-profile/user-profile.component';
import { ChansonsComponent } from './chansons/chansons.component';
import { canActivateAuthRole } from './guards/auth-role.guard';

export const routes: Routes = [
  { path: '', redirectTo: 'chansons', pathMatch: 'full' },
  
  {
    path: 'chansons',
    component: ChansonsComponent,
    canActivate: [canActivateAuthRole],
    data: { role: 'ADMIN' }
  },
  { path: 'profile', component: UserProfileComponent },
  { path: 'forbidden', component: ForbiddenComponent }
];
