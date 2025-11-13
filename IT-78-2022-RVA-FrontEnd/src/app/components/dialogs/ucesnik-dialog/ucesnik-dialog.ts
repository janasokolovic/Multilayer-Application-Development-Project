import { Component, Inject } from '@angular/core';
import { MAT_DIALOG_DATA, MatDialogRef, MatDialogModule } from '@angular/material/dialog';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatButtonModule } from '@angular/material/button';
import { MatInputModule } from '@angular/material/input';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { MatSnackBar } from '@angular/material/snack-bar';
import { UcesnikService } from '../../../services/ucesnik-service';
import { Ucesnik } from '../../../models/ucesnik';
@Component({
  selector: 'app-ucesnik-dialog',
  imports: [
    MatDialogModule,
    MatFormFieldModule,
    MatButtonModule,
    MatInputModule,
    FormsModule,
    CommonModule,
  ],
  templateUrl: './ucesnik-dialog.html',
  styleUrl: './ucesnik-dialog.css'
})
export class UcesnikDialog {
  flag!:number;

  constructor(
    private snackBar: MatSnackBar,
    private dialogRef: MatDialogRef<UcesnikDialog>,
    private ucesnikService: UcesnikService,
    @Inject(MAT_DIALOG_DATA) public data: Ucesnik

  ){}
   public add(): void {
    this.ucesnikService.createUcesnik(this.data).subscribe({
      next: (data) => {
        this.dialogRef.close(1);
        this.snackBar.open(
          `Ucesnik with naziv: ${data.ime} has been successfully created!`,
          'Okay',
          { duration: 2500 }
        );
      },
      error: (error) => {
        this.snackBar.open(
          'There was an issue while creating a new instance of Ucesnik',
          'Okay',
          { duration: 2500 }
        );
        console.log(error.message);
      },
    });
  }
  public update(): void {
    this.ucesnikService.updateUcesnik(this.data).subscribe({
      next: (data) => {
        this.dialogRef.close(1);
        this.snackBar.open(
          `Ucesnik with naziv: ${data.naziv} has been successfully updated!`,
          'Okay',
          { duration: 2500 }
        );
      },
      error: (error) => {
        this.snackBar.open(
          'There was an issue while updating a new instance of Ucesnik',
          'Okay',
          { duration: 2500 }
        );
        console.log(error.message);
      },
    });
  }

  public delete(): void {
    this.ucesnikService.deleteUcesnik(this.data.id).subscribe({
      next: (response) => {
        this.dialogRef.close(1);
        this.snackBar.open(response, 'Okay', { duration: 2500 });
      },
      error: (error) => {
        this.snackBar.open(
          'There was an issue while deleting selected instance of Ucesnik',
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
}