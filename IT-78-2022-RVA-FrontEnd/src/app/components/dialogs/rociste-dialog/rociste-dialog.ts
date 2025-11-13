import { Component, Inject } from '@angular/core';
import { Ucesnik } from '../../../models/ucesnik';
import { MatSnackBar } from '@angular/material/snack-bar';
import { MAT_DIALOG_DATA, MatDialogModule, MatDialogRef } from '@angular/material/dialog';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatSelectModule } from '@angular/material/select';
import { CommonModule } from '@angular/common';
import { MatButtonModule } from '@angular/material/button';
import { FormsModule } from '@angular/forms';
import { RocisteService } from '../../../services/rociste-service';
import { Rociste } from '../../../models/rociste';
import { SudService } from '../../../services/sud-service';
import { UcesnikService } from '../../../services/ucesnik-service';
import { MatDatepickerModule } from '@angular/material/datepicker';
import { MatNativeDateModule } from '@angular/material/core';

@Component({
  selector: 'app-rociste-dialog',
  imports: [
    MatDatepickerModule,
    MatNativeDateModule,
    MatFormFieldModule,
    MatInputModule,
    MatSelectModule,
    CommonModule,
    MatDialogModule,
    MatButtonModule,
    FormsModule,],
  templateUrl: './rociste-dialog.html',
  styleUrl: './rociste-dialog.css'
})
export class RocisteDialog {
  flag!: number;
  ucesnici!: Ucesnik[];

  constructor(
    private snackBar: MatSnackBar,
    private dialogRef: MatDialogRef<RocisteDialog>,
    private rocisteService: RocisteService,
    @Inject(MAT_DIALOG_DATA) public data: Rociste,
    private ucesnikService: UcesnikService
  ) {}

  ngOnInit(): void {
    this.ucesnikService.getAllUcesniks().subscribe((data) => {
      this.ucesnici = data;
    });
  }

  public add(): void {
    this.rocisteService.createRociste(this.data).subscribe({
      next: (data) => {
        this.dialogRef.close(1);
        this.snackBar.open(
          `Rociste with naziv: ${data.id} has been successfully created!`,
          'Okay',
          { duration: 2500 }
        );
      },
      error: (error) => {
        this.snackBar.open(
          'There was an issue while creating a new instance of Rociste',
          'Okay',
          { duration: 2500 }
        );
        console.log(error.message);
      },
    });
  }

  public update(): void {
    this.rocisteService.updateRociste(this.data).subscribe({
      next: (data) => {
        this.dialogRef.close(1);
        this.snackBar.open(
          `Rociste with naziv: ${data.id} has been successfully updated!`,
          'Okay',
          { duration: 2500 }
        );
      },
      error: (error) => {
        this.snackBar.open(
          'There was an issue while updating a new instance of Rociste',
          'Okay',
          { duration: 2500 }
        );
        console.log(error.message);
      },
    });
  }

  public delete(): void {
    this.rocisteService.deleteRociste(this.data.id).subscribe({
      next: (response) => {
        this.dialogRef.close(1);
        this.snackBar.open(response, 'Okay', { duration: 2500 });
      },
      error: (error) => {
        this.snackBar.open(
          'There was an issue while deleting selected instance of Rociste',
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

  public compare(a: Rociste, b: Rociste) {
    return a.id == b.id;
  }
}