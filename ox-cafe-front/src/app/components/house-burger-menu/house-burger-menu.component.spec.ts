import { ComponentFixture, TestBed } from '@angular/core/testing';

import { HouseBurgerMenuComponent } from './house-burger-menu.component';

describe('HouseBurgerMenuComponent', () => {
  let component: HouseBurgerMenuComponent;
  let fixture: ComponentFixture<HouseBurgerMenuComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [HouseBurgerMenuComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(HouseBurgerMenuComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
