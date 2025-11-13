import { Component, OnInit, ViewChild } from '@angular/core';
import { MatTableDataSource, MatTableModule } from '@angular/material/table';
import { MatIconModule } from '@angular/material/icon';
import { MatToolbarModule } from '@angular/material/toolbar';
import { Ucesnik } from '../../../models/ucesnik';
import { UcesnikService } from '../../../services/ucesnik-service';
import { MatDialog } from '@angular/material/dialog';
import { UcesnikDialog } from '../../dialogs/ucesnik-dialog/ucesnik-dialog';
import { MatSort, MatSortModule } from '@angular/material/sort';
import { MatPaginator, MatPaginatorModule } from '@angular/material/paginator';

@Component({
  selector: 'app-ucesnik-component',
  imports: [MatTableModule, MatIconModule, MatToolbarModule, MatSortModule, MatPaginatorModule],
  templateUrl: './ucesnik-component.html',
  styleUrl: './ucesnik-component.css'
})
export class UcesnikComponent implements OnInit{
  displayedColumns=['id', 'ime','prezime', 'mbr','status', 'actions' ];
  dataSource!: MatTableDataSource<Ucesnik>;

  constructor(private ucesnikService: UcesnikService, private dialog: MatDialog){}

  @ViewChild(MatSort, { static: false }) sort!: MatSort;
  @ViewChild(MatPaginator, { static: false }) paginator!: MatPaginator;


  ngOnInit(): void {
    this.loadData();
  }
  public loadData(): void {
    this.ucesnikService.getAllUcesniks().subscribe({
      next: (data) => {
        console.log(data);
        this.dataSource = new MatTableDataSource<Ucesnik>(data);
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
    ime?: String,
    prezime?: String,
    mbr?: String,
    status?:String
  ): void {
    const ref = this.dialog.open(UcesnikDialog, { data: { id, ime, prezime, mbr, status } });
    ref.componentInstance.flag = flag;
    ref.afterClosed().subscribe((response) => {
      if (response === 1) {
        this.ngOnInit();
      }
    });
  }

}