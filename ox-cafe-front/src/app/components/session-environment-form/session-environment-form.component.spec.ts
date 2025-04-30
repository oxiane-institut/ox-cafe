import { ComponentFixture, TestBed } from '@angular/core/testing';

import { SessionEnvironmentFormComponent } from './session-environment-form.component';

describe('SessionEnvironmentFormComponent', () => {
  let component: SessionEnvironmentFormComponent;
  let fixture: ComponentFixture<SessionEnvironmentFormComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [SessionEnvironmentFormComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(SessionEnvironmentFormComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
