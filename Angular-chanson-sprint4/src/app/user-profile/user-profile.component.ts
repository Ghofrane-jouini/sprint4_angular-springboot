import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import Keycloak from 'keycloak-js';
import { User } from '../model/user.model';

@Component({
  selector: 'app-user-profile',
  imports: [CommonModule],
  templateUrl: './user-profile.component.html',
  styleUrls: ['./user-profile.component.css']
})
export class UserProfileComponent implements OnInit {
  user: User | undefined;

  constructor(private readonly keycloak: Keycloak) {}

  ngOnInit() {
    if (this.keycloak?.authenticated) {
      const token = this.keycloak.tokenParsed;
      this.user = {
        name: `${token?.['given_name'] ?? ''} ${token?.['family_name'] ?? ''}`.trim(),
        email: token?.['email'],
        username: token?.['preferred_username']
      };
    }
  }
}