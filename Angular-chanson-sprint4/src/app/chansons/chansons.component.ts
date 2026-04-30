import { Component, OnInit } from '@angular/core';
import { Chanson } from '../model/chanson.model';
import { ChansonService } from '../services/chanson.service';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-chansons',
  imports: [CommonModule],
  templateUrl: './chansons.component.html',
  styleUrl: './chansons.component.css'
})
export class ChansonsComponent implements OnInit {

  chansons!: Chanson[];

  constructor(private chansonService: ChansonService) {}

  ngOnInit(): void {
    this.chargerChansons();
  }

  chargerChansons() {
    this.chansonService.listeChansons().subscribe(chansons => {
      console.log(chansons);
      this.chansons = chansons;
    });
  }
}
