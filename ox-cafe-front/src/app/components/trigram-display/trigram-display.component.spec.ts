import { ComponentFixture, TestBed } from '@angular/core/testing';

import { TrigramDisplayComponent } from './trigram-display.component';

describe('TrigramDisplayComponent', () => {
  let component: TrigramDisplayComponent;
  let fixture: ComponentFixture<TrigramDisplayComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [TrigramDisplayComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(TrigramDisplayComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
