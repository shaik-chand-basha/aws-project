package projects.aws.ec.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import jakarta.annotation.PostConstruct;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.AwsCredentialsProvider;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;

@Configuration
public class S3Config {

	@Value("${cloud.aws.s3.access-key}")
	private String accessKey;

	@Value("${cloud.aws.s3.secret-key}")
	private String secretKey;

	@Value("${cloud.aws.s3.region}")
	private String region;

	@Bean
	S3Client s3Client() {
		AwsBasicCredentials basicCredentials = AwsBasicCredentials.create(accessKey,secretKey );
		S3Client s3Client = S3Client.builder().region(Region.of(region))
				.credentialsProvider(StaticCredentialsProvider.create(basicCredentials)).build();
		return s3Client;
	}
	
	
}
