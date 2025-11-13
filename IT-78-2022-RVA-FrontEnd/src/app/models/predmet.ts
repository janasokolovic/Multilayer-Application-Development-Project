import { Sud } from "./sud";

export class Predmet{
    id!:number;
    brojpr!: String;
    opis!: String;
    datum_pocetka!: Date;
    aktivan!: boolean;
    sud!: Sud;
}