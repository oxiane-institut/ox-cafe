import { ComponentFixture, TestBed } from '@angular/core/testing';

import { AddTraineeFormComponent } from './add-trainee-form.component';

describe('TraineeAddingComponent', () => {
  let component: AddTraineeFormComponent;
  let fixture: ComponentFixture<AddTraineeFormComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [AddTraineeFormComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(AddTraineeFormComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
