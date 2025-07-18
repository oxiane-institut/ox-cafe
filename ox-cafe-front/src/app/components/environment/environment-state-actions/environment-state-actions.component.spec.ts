import { ComponentFixture, TestBed } from '@angular/core/testing';

import { EnvironmentStateActionsComponent } from './environment-state-actions.component';

describe('EnvironmentStateActionsComponent', () => {
  let component: EnvironmentStateActionsComponent;
  let fixture: ComponentFixture<EnvironmentStateActionsComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [EnvironmentStateActionsComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(EnvironmentStateActionsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
