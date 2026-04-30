import { Component, effect, inject, HostListener } from '@angular/core';
import { RouterLink, RouterOutlet } from '@angular/router';
import Keycloak, { KeycloakProfile } from 'keycloak-js';
import {
  HasRolesDirective,
  KEYCLOAK_EVENT_SIGNAL,
  KeycloakEventType,
  typeEventArgs,
  ReadyArgs
} from 'keycloak-angular';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet, RouterLink, HasRolesDirective],
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent {
  public profile?: KeycloakProfile;
  authenticated = false;
  keycloakStatus: string | undefined;
  menuOpen = false;
  chansonsOpen = false;
  connexionOpen = false;
  loggedUser: string = '';

  private readonly keycloak = inject(Keycloak);
  private readonly keycloakSignal = inject(KEYCLOAK_EVENT_SIGNAL);

  constructor() {
    effect(() => {
      const keycloakEvent = this.keycloakSignal();
      this.keycloakStatus = keycloakEvent.type;
      if (keycloakEvent.type === KeycloakEventType.Ready) {
        this.authenticated = typeEventArgs<ReadyArgs>(keycloakEvent.args);
        this.updateUserName();
      }
      if (keycloakEvent.type === KeycloakEventType.AuthLogout) {
        this.authenticated = false;
        this.loggedUser = '';
      }
    });
  }

  private updateUserName(): void {
    if (this.keycloak?.authenticated && this.keycloak.tokenParsed) {
      const token = this.keycloak.tokenParsed;
      const firstName = token['given_name'] || '';
      const lastName = token['family_name'] || '';
      this.loggedUser = `${firstName} ${lastName}`.trim();
    }
  }

  @HostListener('document:click')
  closeAll() {
    this.menuOpen = false;
    this.chansonsOpen = false;
    this.connexionOpen = false;
  }

  toggleMenu(event: Event) {
    event.stopPropagation();
    this.menuOpen = !this.menuOpen;
    this.chansonsOpen = false;
    this.connexionOpen = false;
  }

  toggleChansons(event: Event) {
    event.stopPropagation();
    this.chansonsOpen = !this.chansonsOpen;
    this.menuOpen = false;
    this.connexionOpen = false;
  }

  toggleConnexion(event: Event) {
    event.stopPropagation();
    this.connexionOpen = !this.connexionOpen;
    this.menuOpen = false;
    this.chansonsOpen = false;
  }

  login() { this.keycloak.login(); }
  logout() { this.keycloak.logout(); }
}