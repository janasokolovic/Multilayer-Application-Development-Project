import { Predmet } from "./predmet";
import { Ucesnik } from "./ucesnik";

export class Rociste {
    id!:number;
    datumrocista!: Date;
    sudnica!: String;
    ucesnik!: Ucesnik;
    predmet!: Predmet;
}