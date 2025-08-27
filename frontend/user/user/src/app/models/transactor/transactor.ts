import { Offer } from "../offer/offer";

export class Transactor {

    id?: string;
    firstName!: string;
    lastName!: string;
    email!: string;
    password!: string;
    birthday!: Date;
    address!: string;
    phoneNumber!: string;
    verified?: boolean = false;
    subscribed?: boolean = false;
    offers?: Offer[] = [];

}
