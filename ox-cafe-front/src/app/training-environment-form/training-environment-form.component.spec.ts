import { ComponentFixture, TestBed } from '@angular/core/testing';

import { TrainingEnvironmentFormComponent } from './training-environment-form.component';

describe('TrainingEnvironmentFormComponent', () => {
  let component: TrainingEnvironmentFormComponent;
  let fixture: ComponentFixture<TrainingEnvironmentFormComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [TrainingEnvironmentFormComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(TrainingEnvironmentFormComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
