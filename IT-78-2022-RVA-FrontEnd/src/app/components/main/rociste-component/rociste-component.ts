import { Component, Input, OnChanges, OnInit, SimpleChanges, ViewChild } from '@angular/core';
import { MatTableDataSource, MatTableModule } from '@angular/material/table';
import { Rociste } from '../../../models/rociste';
import { Predmet } from '../../../models/predmet';
import { MatDialog } from '@angular/material/dialog';
import { RocisteService } from '../../../services/rociste-service';
import { Ucesnik } from '../../../models/ucesnik';
import { MatIconModule } from '@angular/material/icon';
import { MatToolbarModule } from '@angular/material/toolbar';
import { RocisteDialog } from '../../dialogs/rociste-dialog/rociste-dialog';
import { CommonModule, DatePipe } from '@angular/common';
import { MatSort, MatSortModule } from '@angular/material/sort';
import { MatPaginator, MatPaginatorModule } from '@angular/material/paginator';

@Component({
  selector: 'app-rociste',
  imports: [MatTableModule, MatIconModule, MatToolbarModule,DatePipe,CommonModule, MatSortModule, MatPaginatorModule],
  templateUrl: './rociste-component.html',
  styleUrl: './rociste-component.css'
})
export class RocisteComponent implements OnChanges, OnInit{
  displayedColumns = ['id', 'datumrocista', 'sudnica', 'ucesnik', 'actions'];
  dataSource!: MatTableDataSource<Rociste>;

  @Input()
  childSelectedPredmet!: Predmet;

  constructor(
    private rocisteService: RocisteService,
    private dialog: MatDialog
  ) {}

  @ViewChild(MatSort, { static: false }) sort!: MatSort;
  @ViewChild(MatPaginator, { static: false }) paginator!: MatPaginator;

  ngOnChanges(changes: SimpleChanges): void {
    this.loadData();
  }

  ngOnInit(): void {
    this.loadData();
  }

  public loadData(): void {
    this.rocisteService.getRocisteByPredmet(this.childSelectedPredmet.id).subscribe({
      next: (data) => {
        console.log(data);
        this.dataSource = new MatTableDataSource<Rociste>(data);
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
    datumrocista?: Date,
    sudnica?: String,
    ucesnik?: Ucesnik
  ): void {
    const ref = this.dialog.open(RocisteDialog, {
      data: { id, datumrocista, sudnica, ucesnik },
    });
    ref.componentInstance.flag = flag;
    ref.componentInstance.data.predmet = this.childSelectedPredmet;
    ref.afterClosed().subscribe((response) => {
      if (response === 1) {
        this.ngOnInit();
      }
    });
  }
}