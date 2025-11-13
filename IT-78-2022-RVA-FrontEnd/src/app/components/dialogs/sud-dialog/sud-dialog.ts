import { Component, Inject } from '@angular/core';
import { MatSnackBar } from '@angular/material/snack-bar';
import { MAT_DIALOG_DATA, MatDialogRef, MatDialogModule } from '@angular/material/dialog';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatButtonModule } from '@angular/material/button';
import { MatInputModule } from '@angular/material/input';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { Sud } from '../../../models/sud';
import { SudService } from '../../../services/sud-service';

@Component({
  selector: 'app-sud-dialog',
  imports: [MatDialogModule, MatFormFieldModule, MatButtonModule, MatInputModule,FormsModule, CommonModule],  templateUrl: './sud-dialog.html',
  styleUrl: './sud-dialog.css'
})
export class SudDialog {
  flag! : number;
  constructor(
    private snackBar:MatSnackBar,
    private dialogRef: MatDialogRef<SudDialog>,
    private sudService:SudService,
    @Inject(MAT_DIALOG_DATA) public data : Sud
  ){}
  public add(): void{
    this.sudService.createSud(this.data).subscribe({
      next : (data) =>{
        this.dialogRef.close(1);
        this.snackBar.open(`Sud with naziv: ${data.naziv} has been successfully created!`, 'Okay',{duration:2500});

      },
      error : error =>{
        this.snackBar.open('There was an issue while creating a new instance of Sud', 'Okay', {duration:2500});
        console.log(error.message);
      }
      
    }
  )
  }

   public update(): void{
      this.sudService.updateSud(this.data).subscribe({
      next : (data) =>{
        this.dialogRef.close(1);
        this.snackBar.open(`Sud with naziv: ${data.naziv} has been successfully updated!`, 'Okay',{duration:2500});

      },
      error : error =>{
        this.snackBar.open('There was an issue while updating a new instance of Sud', 'Okay', {duration:2500});
        console.log(error.message);
      }
      
    }
  )
  }
   public delete(): void{
      this.sudService.deleteSud(this.data.id).subscribe({
      next : (response) =>{
        this.dialogRef.close(1);
        this.snackBar.open(response, 'Okay',{duration:2500});

      },
      error : error =>{
        this.snackBar.open('There was an issue while deleting selected instance of Sud', 'Okay', {duration:2500});
        console.log(error.message);
      }
      
    }
  )
  }
   public cancel(): void{
    this.dialogRef.close();
    this.snackBar.open('You have given up on changes', 'Okay', {duration: 2500});
  }


}