/*
 * Copyright 2019 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.emv.qrcode.core.model.mpm;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.nullValue;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.apache.commons.lang3.StringUtils;
import org.junit.jupiter.api.Test;

public class TagLengthStringTest {

  @Test
  public void testSuccessToString() {
    final TagLengthString tagLengthString = new TagLengthString();

    tagLengthString.setTag("02");
    tagLengthString.setValue("1234");

    assertThat(tagLengthString.toString(), equalTo("02041234"));
    assertThat(new TagLengthString("02", "1234").toString(), equalTo("02041234"));
  }

  @Test
  public void testSuccessToStringWhenValueIsNull() {
    final TagLengthString tagLengthString = new TagLengthString();

    tagLengthString.setTag("02");
    tagLengthString.setValue(null);

    assertThat(tagLengthString.toString(), equalTo(StringUtils.EMPTY));
  }

  @Test
  public void testSuccessToStringWhenValueIsEmpty() {
    final TagLengthString tagLengthString = new TagLengthString();

    tagLengthString.setTag("02");
    tagLengthString.setValue(StringUtils.EMPTY);

    assertThat(tagLengthString.toString(), equalTo(StringUtils.EMPTY));
  }

  @Test
  public void testConstructorWithMaxLengthSuccess() {
    final TagLengthString tagLengthString = new TagLengthString("02", "1234", 10);

    assertThat(tagLengthString.getTag(), equalTo("02"));
    assertThat(tagLengthString.getValue(), equalTo("1234"));
    assertThat(tagLengthString.getMaxLength(), equalTo(10));
  }

  @Test
  public void testConstructorWithMaxLengthWhenValueAtLimit() {
    final TagLengthString tagLengthString = new TagLengthString("02", "1234", 4);

    assertThat(tagLengthString.getValue(), equalTo("1234"));
    assertThat(tagLengthString.getMaxLength(), equalTo(4));
  }

  @Test
  public void testConstructorWithMaxLengthWhenValueExceedsLimit() {
    final IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
      new TagLengthString("02", "12345", 4);
    });

    assertThat(exception.getMessage(), equalTo("Value length 5 exceeds maximum allowed length 4"));
  }

  @Test
  public void testConstructorWithMaxLengthWhenValueIsNull() {
    final TagLengthString tagLengthString = new TagLengthString("02", null, 4);

    assertThat(tagLengthString.getValue(), nullValue());
    assertThat(tagLengthString.getMaxLength(), equalTo(4));
  }

  @Test
  public void testConstructorWithoutMaxLengthBackwardCompatible() {
    final TagLengthString tagLengthString = new TagLengthString("02", "1234567890");

    assertThat(tagLengthString.getValue(), equalTo("1234567890"));
    assertThat(tagLengthString.getMaxLength(), nullValue());
  }

  @Test
  public void testSetValueWithMaxLengthSuccess() {
    final TagLengthString tagLengthString = new TagLengthString();
    tagLengthString.setTag("02");
    tagLengthString.setMaxLength(10);
    tagLengthString.setValue("1234");

    assertThat(tagLengthString.getValue(), equalTo("1234"));
  }

  @Test
  public void testSetValueWithMaxLengthWhenValueExceedsLimit() {
    final TagLengthString tagLengthString = new TagLengthString();
    tagLengthString.setTag("02");
    tagLengthString.setMaxLength(4);

    final IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
      tagLengthString.setValue("12345");
    });

    assertThat(exception.getMessage(), equalTo("Value length 5 exceeds maximum allowed length 4"));
  }

  @Test
  public void testSetValueWithNullMaxLengthNoValidation() {
    final TagLengthString tagLengthString = new TagLengthString();
    tagLengthString.setTag("02");
    tagLengthString.setValue("1234567890");

    assertThat(tagLengthString.getValue(), equalTo("1234567890"));
    assertThat(tagLengthString.getMaxLength(), nullValue());
  }

  @Test
  public void testSetValueWithMaxLengthWhenValueIsNull() {
    final TagLengthString tagLengthString = new TagLengthString();
    tagLengthString.setTag("02");
    tagLengthString.setMaxLength(4);
    tagLengthString.setValue(null);

    assertThat(tagLengthString.getValue(), nullValue());
  }

  @Test
  public void testNoArgConstructorBackwardCompatible() {
    final TagLengthString tagLengthString = new TagLengthString();

    assertThat(tagLengthString.getTag(), nullValue());
    assertThat(tagLengthString.getValue(), nullValue());
    assertThat(tagLengthString.getMaxLength(), nullValue());
  }

}
