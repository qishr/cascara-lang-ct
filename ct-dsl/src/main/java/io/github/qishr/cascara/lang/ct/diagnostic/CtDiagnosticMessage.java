// License & Terms
//
// This file is part of **Cascara CT**.
//
// **Cascara CT** is free software: you can redistribute
// it and/or modify them without restriction under the terms of
// the MIT License.
//
// This program is distributed in the hope that it will be useful,
// but WITHOUT ANY WARRANTY; without even the implied warranty of
// MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
// MIT License for more details.

package io.github.qishr.cascara.lang.ct.diagnostic;

import io.github.qishr.cascara.common.i18n.LocalizableMessage;

public enum CtDiagnosticMessage implements LocalizableMessage {

    UNEXPECTED("CTDSL-101", "Unexpected error: {0}"),
    ERROR("CTDSL-102", "{0}"),
    WARN("CTDSL-103", "{0}"),
    INFO("CTDSL-104", "{0}"),

    UNEXPECTED_CHAR("CTDSL-111", "Unexpected character {0}"),
    UNEXPECTED_TOKEN("CTDSL-112", "Unexpected token {0}"),
    UNKNOWN("CTDSL-113", "Unknown {0}"),
    EXPECTED("CTDSL-114", "Expected {0} but was {1}"),
    UNSCANNED_CHARS("CTDSL-115", "Unscanned characters"),

    UNEXPECTED_NODE("CTDSL-201", "Unexpected node: {0}"),
    UNIMPLEMENTED("CTDSL-202", "Unimplemented: {0}"),
    INCLUDE_FAILED("CTDSL-203", "Unable to inclue file: {0}"),

    UNDEFINED_CLASS("CTDSL-301", "Class '{0}' is undefined"),
    UNDEFINED_VARIABLE("CTDSL-302", "Variable '{0}' is undefined"),
    UNDEFINED_FORMAT("CTDSL-303", "Format '{0}' is undefined"),
    UNDEFINED_COLOR("CTDSL-304", "Color '{0}' is undefined"),
    UNDEFINED_PROPERTY("CTDSL-305", "Property '{0}' is undefined"),
    UNDEFINED_PALETTE("CTDSL-306", "Palette '{0}' is undefined"),
    UNDEFINED_TEMPLATE("CTDSL-307", "Template '{0}' is undefined"),
    UNDEFINED_METHOD("CTDSL-308", "Method '{0}' is undefined"),
    NESTED_COLLECTION("CTDSL-309", "Collections must not be nested"),
    INVALID_ESCAPE("CTDSL-310", "Invalid escape character '{0}'"),
    UNDECLARED_TEMPLATE_FORMAT("CTDSL-311", "No template declated in format '{0}'"),

    UNEXPECTED_STATEMENT("CTDSL-311", "Unexpected statement: {0}"),
    MISSING_TEMPLATE_ID("CTDSL-312", "Missing template ID: {0}"),
    MISSING_SEPARATOR("CTDSL-313", "Missing separator"),
    VARIABLE_REDECLARED("CTDSL-314", "Variable redeclared: {0}"),
    VARIABLE_CREATE_FAILED("CTDSL-315", "Failed to create variable: {0}"),
    ASSIGNMENT_FAILED("CTDSL-316", "Assignment failed"),
    WRONG_RETURN_TYPE("CTDSL-317", "Wrong return type: {0}"),
    NO_PROPERTY_TYPE("CTDSL-318", "Property '{0}' does not exist for type '{1}'"),
    NO_PROPERTY_VAR("CTDSL-319", "Property '{0}' does not exist for variable '{1}'"),
    VAR_NOT_COLOR("CTDSL-320", "Variable '{0}' is not a Color"),
    VAR_NOT_PALETTE("CTDSL-321", "Variable '{0}' is not a palette"),
    INVALID_COLOR("CTDSL-322", "Invalid color: {0}");

    private final String code;
    private final String format;

    CtDiagnosticMessage(String code, String format) {
        this.code = code;
        this.format = format;
    }

    @Override public String getCode() { return code; }
    @Override public String getFormat() { return format; }
}