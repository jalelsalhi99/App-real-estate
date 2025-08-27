export class CreditCard {

    cardNumber: string = '';
    cardHolderName: string = '';
    expirationDate: string = '';
    cvv: string = '';
    isValid: boolean = false;
    
    constructor() {}
    
    validateCard(): boolean {
        // Simple validation logic for demonstration purposes
        this.isValid = this.cardNumber.length === 16 && 
                     this.cvv.length === 3 && 
                     this.expirationDate !== '' && 
                     this.cardHolderName.trim() !== '';
        return this.isValid;
    }
}
