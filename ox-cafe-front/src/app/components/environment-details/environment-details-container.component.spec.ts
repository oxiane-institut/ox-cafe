import { ComponentFixture, TestBed } from '@angular/core/testing';

import { EnvironmentDetailsContainerComponent } from './environment-details-container.component';

describe('EnvironmentDetailsContainerComponent', () => {
  let component: EnvironmentDetailsContainerComponent;
  let fixture: ComponentFixture<EnvironmentDetailsContainerComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [EnvironmentDetailsContainerComponent],
    }).compileComponents();

    fixture = TestBed.createComponent(EnvironmentDetailsContainerComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
