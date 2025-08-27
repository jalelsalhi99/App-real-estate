export class VerificationMailBodyRequest {
  mailTo!: string;
  subject!: string;
  message!: string;
  userMail!: string;

  verificationCode!: string;
  firstName!: string;
  lastName!: string;

}
