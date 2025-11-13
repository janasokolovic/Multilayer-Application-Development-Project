import { Component, OnInit, ViewChild } from '@angular/core';
import { MatTableDataSource, MatTableModule } from '@angular/material/table';
import { MatDialog } from '@angular/material/dialog';
import { MatIconModule } from '@angular/material/icon';
import { MatToolbarModule } from '@angular/material/toolbar';
import { CommonModule, DatePipe } from '@angular/common';
import { Predmet } from '../../../models/predmet';
import { PredmetService } from '../../../services/predmet-service';
import { Sud } from '../../../models/sud';
import { PredmetDialog } from '../../dialogs/predmet-dialog/predmet-dialog';
import { RocisteComponent } from '../rociste-component/rociste-component';
import { MatSort, MatSortModule } from '@angular/material/sort';
import { MatPaginator, MatPaginatorModule } from '@angular/material/paginator';

@Component({
  selector: 'app-predmet-component',
  imports: [ MatTableModule,
    MatIconModule,
    MatToolbarModule,
    DatePipe,
    RocisteComponent,
    CommonModule,
    MatSortModule,
     MatPaginatorModule],
  templateUrl: './predmet-component.html',
  styleUrl: './predmet-component.css'
})
export class PredmetComponent implements OnInit{
displayedColumns = ['id', 'brojpr', 'opis', 'datum_pocetka', 'aktivan', 'sud', 'actions'];
  dataSource!: MatTableDataSource<Predmet>;
  parentSelectedPredmet!: Predmet;

  constructor(private predmetService: PredmetService, private dialog: MatDialog) {}
  
  @ViewChild(MatSort, { static: false }) sort!: MatSort;
  @ViewChild(MatPaginator, { static: false }) paginator!: MatPaginator;

  ngOnInit(): void {
    this.loadData();
  }

  public loadData(): void {
    this.predmetService.getAllPredmets().subscribe({
      next: (data) => {
        console.log(data);
        this.dataSource = new MatTableDataSource<Predmet>(data);
        this.dataSource.sort = this.sort;
        this.dataSource.paginator = this.paginator;
      },
      error: (error) => {
        console.log(error.message);
      },
    });
  }

  public openDialog(
    flag: number,
    id?: number,
    brojpr?: String,
    opis?: String,
    datum_pocetka?: Date,
    aktivan?: boolean,
    sud?: Sud
  ): void {
    const ref = this.dialog.open(PredmetDialog, {
      data: { id, brojpr, opis, datum_pocetka, aktivan, sud },
    });
    ref.componentInstance.flag = flag;
    ref.afterClosed().subscribe((response) => {
      if (response === 1) {
        this.ngOnInit();
      }
    });
  }

  public selectRow(row: Predmet): void {
    this.parentSelectedPredmet = row;
  }
}