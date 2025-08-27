import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ConversationlistComponent } from './conversationlist.component';

describe('ConversationlistComponent', () => {
  let component: ConversationlistComponent;
  let fixture: ComponentFixture<ConversationlistComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ConversationlistComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ConversationlistComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
