import { Message } from "../message/message";

export class Conversation {
  id!: string;
  startDate!: Date;
  endDate!: Date;
  offer!: OfferDTO;
  buyer!: BuyerDTO;
  sellerId!: string;
  messages!: Message[];
}

export class OfferDTO {
  id!: string;
  title!: string;
  price!: number;
}

export class BuyerDTO {
  id!: string;
  name!: string;
}