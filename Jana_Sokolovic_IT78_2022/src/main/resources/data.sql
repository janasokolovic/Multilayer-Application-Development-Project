insert into sud(id, naziv, adresa)
values
(nextval('sud_seq'), 'Osnovni sud Kragujevac', 'Kralja Petra I 12, Kragujevac'),
(nextval('sud_seq'), 'Viši sud Subotica', 'Trg Slobode 3, Subotica'),
(nextval('sud_seq'), 'Osnovni sud Užice', 'Nikole Pašića 15, Užice'),
(nextval('sud_seq'), 'Prekršajni sud Zrenjanin', 'Cara Dušana 20, Zrenjanin');

insert into predmet(id, brojpr, opis, datum_pocetka, aktivan, sud)
values
(nextval('predmet_seq'), 'P-321/2021', 'Neovlašćena prodaja narkotika', to_date('12.04.2021.', 'dd.mm.yyyy.'), TRUE, 1),
(nextval('predmet_seq'), 'P-654/2022', 'Utaja poreza', to_date('23.09.2022.', 'dd.mm.yyyy.'), FALSE, 2),
(nextval('predmet_seq'), 'P-202/2023', 'Pronevera novčanih sredstava', to_date('17.05.2023.', 'dd.mm.yyyy.'), TRUE, 3),
(nextval('predmet_seq'), 'P-888/2024', 'Narušavanje javnog reda i mira', to_date('02.02.2024.', 'dd.mm.yyyy.'), TRUE, 4);

insert into ucesnik(id, ime, prezime, mbr, status)
values
(nextval('ucesnik_seq'), 'Stefan', 'Ilić', '0101990501234', 'Tužilac'),
(nextval('ucesnik_seq'), 'Milena', 'Radović', '1204986805678', 'Optuženi'),
(nextval('ucesnik_seq'), 'Nemanja', 'Đorđević', '2507967123456', 'Branilac'),
(nextval('ucesnik_seq'), 'Jelena', 'Lukić', '3105009456789', 'Svedok');

insert into rociste(id, datumrocista, sudnica, ucesnik, predmet)
values
(nextval('rociste_seq'), to_date('14.03.2024.', 'dd.mm.yyyy.'), 'Sudnica 2', 1, 1),
(nextval('rociste_seq'), to_date('28.05.2024.', 'dd.mm.yyyy.'), 'Sudnica 4', 2, 2),
(nextval('rociste_seq'), to_date('09.09.2024.', 'dd.mm.yyyy.'), 'Sudnica 1', 3, 3),
(nextval('rociste_seq'), to_date('22.12.2024.', 'dd.mm.yyyy.'), 'Sudnica 6', 4, 4);

