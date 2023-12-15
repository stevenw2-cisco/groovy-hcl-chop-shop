#!/usr/bin/env groovy
import java.io.File

static void main(String[] args) {
  File f = new File("../accounts.hcl")

  lines = f.readLines()
  def account  = lines.find({it.contains("aws_account_id")}).split("\"")[1].trim()
  def profile  = lines.find({it.contains("aws_profile")}).split("\"")[1].trim()
  def region  = lines.find({it.contains("aws_region")}).split("\"")[1].trim()

  println(sprintf("Account: %s \nProfile: %s \nRegion: %s", account, profile, region))

}