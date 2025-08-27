export class Message {
  id!: string;
  senderId!: string;
  discussionId!: string;
  content!: string;
  sentAt!: Date;

  constructor(senderId: string, discussionId: string, content: string, sentAt: Date) {
    this.senderId = senderId;
    this.discussionId = discussionId;
    this.content = content;
    this.sentAt = sentAt
  }
}