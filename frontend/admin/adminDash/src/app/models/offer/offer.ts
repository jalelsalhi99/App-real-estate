import { AttachedFile } from "../attachedFile/attached-file";

export class Offer {
    id!: string;
    title!: string;
    surface!: number;
    category!: EnumOfferCategory;
    price!: number;
    description!: string;
    negotiation!: boolean;
    status!: EnumStatus;
    transactorId!: string;
    attachedFiles: AttachedFile[] = [];
}

export enum EnumStatus {
    PENDING = 'PENDING',
    ACCEPTED = 'ACCEPTED',
    REJECTED = 'REJECTED',
    SOLD = 'SOLD'
}

export enum EnumOfferCategory {
    HOUSE = 'HOUSE',
    LAND = 'LAND',
    COMMERCIAL_PROPERTY = 'COMMERCIAL_PROPERTY'
}