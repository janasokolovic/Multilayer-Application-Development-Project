import { Component, Inject, OnInit } from '@angular/core';
import { MAT_DIALOG_DATA, MatDialogModule, MatDialogRef } from '@angular/material/dialog';
import { MatSnackBar } from '@angular/material/snack-bar';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatButtonModule } from '@angular/material/button';
import { MatInputModule } from '@angular/material/input';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { MatDatepickerModule } from '@angular/material/datepicker';
import { MatNativeDateModule } from '@angular/material/core';
import { MatSelectModule } from '@angular/material/select';
import { Sud } from '../../../models/sud';
import { PredmetService } from '../../../services/predmet-service';
import { Predmet } from '../../../models/predmet';
import { SudService } from '../../../services/sud-service';

@Component({
  selector: 'app-predmet-dialog',
  imports: [MatDatepickerModule,
    MatNativeDateModule,
    MatFormFieldModule,
    MatInputModule,
    MatSelectModule,
    CommonModule,
    MatDialogModule,
    MatButtonModule,
    FormsModule,
  ],
  templateUrl: './predmet-dialog.html',
  styleUrl: './predmet-dialog.css'
})
export class PredmetDialog implements OnInit {
   flag!: number;
   sudovi!: Sud[];

    constructor(
    private snackBar: MatSnackBar,
    private dialogRef: MatDialogRef<PredmetDialog>,
    private predmetService: PredmetService,
    @Inject(MAT_DIALOG_DATA) public data: Predmet,
    private sudService: SudService
  ) {}

  ngOnInit(): void {
    this.sudService.getAllSuds().subscribe((data) => {
      this.sudovi = data;
    });
  }

  public add(): void {
    this.predmetService.createPredmet(this.data).subscribe({
      next: (data) => {
        this.dialogRef.close(1);
        this.snackBar.open(
          `Predmet with naziv: ${data.id} has been successfully created!`,
          'Okay',
          { duration: 2500 }
        );
      },
      error: (error) => {
        this.snackBar.open(
          'There was an issue while creating a new instance of Predmet',
          'Okay',
          { duration: 2500 }
        );
        console.log(error.message);
      },
    });
  }
    public update(): void {
    this.predmetService.updatePredmet(this.data).subscribe({
      next: (data) => {
        this.dialogRef.close(1);
        this.snackBar.open(
          `Predmet with naziv: ${data.id} has been successfully updated!`,
          'Okay',
          { duration: 2500 }
        );
      },
      error: (error) => {
        this.snackBar.open(
          'There was an issue while updating a new instance of Predmet',
          'Okay',
          { duration: 2500 }
        );
        console.log(error.message);
      },
    });
  }
  public delete(): void {
    this.predmetService.deletePredmet(this.data.id).subscribe({
      next: (response) => {
        this.dialogRef.close(1);
        this.snackBar.open(response, 'Okay', { duration: 2500 });
      },
      error: (error) => {
        this.snackBar.open(
          'There was an issue while deleting selected instance of Predmet',
          'Okay',
          { duration: 2500 }
        );
        console.log(error.message);
      },
    });
  }
  public cancel(): void {
    this.dialogRef.close();
    this.snackBar.open('You have given up on changes', 'Okay', { duration: 2500 });
  }

  public compare(a: Predmet, b: Predmet) {
    return a.id == b.id;
  }
}