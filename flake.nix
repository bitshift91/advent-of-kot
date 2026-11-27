{
	description = "Advent of Code in Kotlin";

	inputs = {
		nixpkgs.url = "github:NixOS/nixpkgs/nixos-25.11";
	};

	outputs = {self, nixpkgs}:
		let 
			system = "x86_64-linux";
			pkgs = nixpkgs.legacyPackages.${system};
			jdk = pkgs.jdk21;
		in {
			devShells.${system}.default = pkgs.mkShell {
				packages = [ jdk ];
				env.JAVA_HOME = jdk.home;
				shellHook = ''
					ln -sfn ${jdk.home} .jdk
				'';
			};
		};
}
