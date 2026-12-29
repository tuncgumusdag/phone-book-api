#!/usr/bin/env node
/** Raises the project version in pom.xml: `node scripts/bump-version.mjs [patch|minor|major]`. */
import { readFileSync, writeFileSync } from 'node:fs';

const part = process.argv[2] ?? 'patch';
const index = ['major', 'minor', 'patch'].indexOf(part);
if (index < 0) throw new Error(`Use patch, minor or major, not "${part}"`);

const pom = readFileSync('pom.xml', 'utf8');
const pattern = /(<artifactId>phone-book-api<\/artifactId>\s*<version>)(\d+)\.(\d+)\.(\d+)(<\/version>)/;
const match = pom.match(pattern);
if (!match) throw new Error('No project version found in pom.xml');

const numbers = match.slice(2, 5).map(Number);
numbers[index] += 1;
numbers.fill(0, index + 1);
const version = numbers.join('.');
writeFileSync('pom.xml', pom.replace(pattern, `$1${version}$5`));
console.log(`Version ${version}`);
