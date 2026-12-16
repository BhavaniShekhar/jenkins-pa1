resource "aws_security_group" "example" {
  name        = "example-public-ssh"
  description = "Intentionally insecure Checkov training example"

  ingress {
    description = "Intentionally open SSH rule for scanner demonstration"
    from_port   = 22
    to_port     = 22
    protocol    = "tcp"
    cidr_blocks = ["0.0.0.0/0"]
  }
}
