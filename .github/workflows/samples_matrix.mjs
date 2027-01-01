//
//    __                          __
//   / /____ ___ ____  ___  ___ _/ /       This file is provided to you by https://github.com/tegonal/gradle-conventions
//  / __/ -_) _ `/ _ \/ _ \/ _ `/ /        Copyright 2026 Tegonal Genossenschaft, Switzerland <info@tegonal.com>
//  \__/\__/\_, /\___/_//_/\_,_/_/         It is licensed under Apache License, Version 2.0
//         /___/                           Please report bugs and contribute back your improvements
//
//                                         Version: v0.1.0-SNAPSHOT
//##################################
import {createGitHubMatrixBuilder} from './vlsi_matrix_builder.mjs';
import {configureKotlinDefaults, filterValues, generateJvmRows, javaVersionAxis, setMatrix} from "./matrix_commons.mjs";

const {matrix} = createGitHubMatrixBuilder();
// we no longer support jdk 11
configureKotlinDefaults(matrix, {versionAxis: filterValues(javaVersionAxis, x => x !== '11')});
const include = matrix.generateRows(1)
setMatrix(matrix, include);
