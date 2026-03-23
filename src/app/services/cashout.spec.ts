import { TestBed } from '@angular/core/testing';

import { Cashout } from './cashout';

describe('Cashout', () => {
  let service: Cashout;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(Cashout);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
