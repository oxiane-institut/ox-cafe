import { ComponentFixture, TestBed } from '@angular/core/testing';

import { EnvironmentSummaryComponent } from './environment-summary.component';

describe('EnvironmentSummaryComponent', () => {
  let component: EnvironmentSummaryComponent;
  let fixture: ComponentFixture<EnvironmentSummaryComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [EnvironmentSummaryComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(EnvironmentSummaryComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
