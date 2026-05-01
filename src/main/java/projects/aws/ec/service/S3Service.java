package projects.aws.ec.service;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.ListObjectsRequest;

@Service
public class S3Service {

	@Value("${cloud.aws.s3.bucket-name}")
	private String bucket;

	@Autowired
	private S3Client s3Client;

	public Collection<Map<String,String>>  getS3Files() {
		Collection<Map<String, String>> files = s3Client.listObjects(ListObjectsRequest.builder().bucket(bucket).build()).contents().stream()
		.collect(Collectors.toMap(x->x.key(), x->{
			return Map.of("key",x.key(),"lastModified",x.lastModified().toString(),"etag",x.eTag());
		})).values();
		return files;
	}

}