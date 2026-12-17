package com.orderflow.orderflow;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;
import java.math.BigDecimal;


@Getter
@AllArgsConstructor
@EqualsAndHashCode
@ToString
public final class Money {
   private final BigDecimal amount;

   private final String currency;


   // add another Money to this one and returns a new money objects
   public Money add(Money other) {
      if (!this.currency.equals(other.currency)) {
         throw new IllegalArgumentException("Currency mismatch");
      }

      return new Money(this.amount.add(other.amount),this.currency);


   }

}
