package japan.nishi.hiroyuki;

import org.springframework.stereotype.Service;

@Service
public class SampleService implements IExecutableService {

	@Override
	public void execute() {
		System.out.println("Hello Spring Console Application");
		
	}

	
}
