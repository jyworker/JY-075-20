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

import org.apache.commons.lang3.StringUtils;

import com.emv.qrcode.core.model.TLV;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Represents a Tag-Length-Value (TLV) data element for Merchant Presented Mode
 * (MPM) QR codes. This class stores tag and value as strings and provides TLV
 * encoding/decoding functionality.
 *
 * @see TLV
 */
@Getter
@Setter
@NoArgsConstructor
public class TagLengthString implements TLV<String, String> {

  private static final long serialVersionUID = -6482977134879939277L;

  private String tag;

  private String value;

  private Integer maxLength;

  /**
   * Constructs a TagLengthString with the specified tag and value.
   *
   * @param tag   the tag identifier
   * @param value the value to store
   */
  public TagLengthString(final String tag, final String value) {
    this.tag = tag;
    this.value = value;
  }

  /**
   * Constructs a TagLengthString with the specified tag, value, and max length.
   *
   * @param tag       the tag identifier
   * @param value     the value to store
   * @param maxLength the maximum allowed length of the value
   * @throws IllegalArgumentException if the value length exceeds maxLength
   */
  public TagLengthString(final String tag, final String value, final Integer maxLength) {
    this.tag = tag;
    this.maxLength = maxLength;
    validateValueLength(value, maxLength);
    this.value = value;
  }

  /**
   * Sets the value of this TagLengthString.
   *
   * @param value the value to set
   * @throws IllegalArgumentException if the value length exceeds maxLength
   */
  public void setValue(final String value) {
    validateValueLength(value, this.maxLength);
    this.value = value;
  }

  private static void validateValueLength(final String value, final Integer maxLength) {
    if (maxLength != null && value != null && value.length() > maxLength) {
      throw new IllegalArgumentException(
        String.format("Value length %d exceeds maximum allowed length %d", value.length(), maxLength));
    }
  }

  @Override
  public String getTag() {
    return tag;
  }

  @Override
  public String getValue() {
    return value;
  }

  @Override
  public String toString() {

    if (StringUtils.isBlank(value)) {
      return StringUtils.EMPTY;
    }

    return String.format("%s%02d%s", tag, value.length(), value);
  }

}
