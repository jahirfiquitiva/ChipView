#!/usr/bin/env bash
printf "\n\nGetting tag information...\n"
tagInfo=$(
	curl \
		-H "Authorization: token $GITHUB_API_KEY" \
		"${GITHUB_API_URL}/repos/${GITHUB_REPOSITORY}/releases/latest"
)

releaseNameOrg="$(echo "$tagInfo" | jq --compact-output ".tag_name")"
releaseName=$(echo ${releaseNameOrg} | cut -d "\"" -f 2)

cd ./app/build/outputs/apk/release/
printf "\n\nGetting APK file name...\n"
for apk in $(find *.apk -type f); do
	echo "release_tag=$releaseName" >> $GITHUB_ENV
	echo "apk_file=$apk" >> $GITHUB_ENV
	break
done
