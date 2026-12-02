{
	description = "Advent of Code in Kotlin";

	inputs = {
		nixpkgs.url = "github:NixOS/nixpkgs/nixos-25.11";
	};

	outputs = { self, nixpkgs }:
		let
			supportedSystems = [ "x86_64-linux" "aarch64-darwin" ];
			forAllSystems = nixpkgs.lib.genAttrs supportedSystems;
		in {
			devShells = forAllSystems (system:
				let
					pkgs = nixpkgs.legacyPackages.${system};
					jdk = pkgs.jdk21;
				in {
					default = pkgs.mkShellNoCC {
						packages = [ jdk pkgs.ktlint ];
						env.JAVA_HOME = jdk.home;
						shellHook = ''
							ln -sfn ${jdk.home} .jdk
						'';
					};
				}
			);
		};
}
