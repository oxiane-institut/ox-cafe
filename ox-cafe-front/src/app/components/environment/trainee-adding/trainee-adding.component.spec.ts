import { ComponentFixture, TestBed } from '@angular/core/testing';

import { TraineeAddingComponent } from './trainee-adding.component';

describe('TraineeAddingComponent', () => {
  let component: TraineeAddingComponent;
  let fixture: ComponentFixture<TraineeAddingComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [TraineeAddingComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(TraineeAddingComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
