package device;

public class DeviceBean {
	
	private int deviceId;
	private String deviceName;
	private String deviceOS;
	private String KernalVersion;
	private String Manf_Date;
	private String IMEI_Code;
	private String RAM_Details;
	private String DeviceType;
	private String Password;
	private String Confirm_Password;

	public void setDeviceId(int deviceId)
	{
		this.deviceId=deviceId;
	}
	public int getDeviceId()
	{
		return deviceId;
	}
	
	public void setDeviceName(String deviceName)
	{
		this.deviceName=deviceName;
	}
	public String getDeviceName()
	{
		return deviceName;
	}
	
	public void setDeviceOS(String deviceOS)
	{
		this.deviceOS= deviceOS;
	}
	public String getDeviceOS()
	{
		return deviceOS;
	}
	
	public void setKernalVersion(String KernalVersion)
	{
		this.KernalVersion= KernalVersion;
	}
	public String getKernalVersion()
	{
		return KernalVersion;
	}
	
	public void setManf_Date(String Manf_Date)
	{
		this.Manf_Date =Manf_Date;
	}
	public String getManf_Date()
	{
		return Manf_Date;
	}
	
	public void  setIMEI_Code(String IMEI_Code )
	{
		this.IMEI_Code= IMEI_Code;
	}
	public String getIMEI_Code()
	{
		return IMEI_Code;
	}
	
	public void setRAM_Details(String RAM_Details )
	{
		this.RAM_Details=RAM_Details;
	}
	public String getRAM_Details()
	{
		return RAM_Details;
	}
	
	public void setDeviceType(String DeviceType)
	{
		this.DeviceType=DeviceType;
	}
	
	public String getDeviceType()
	{
		return DeviceType;
	}
	
	public void setPassword(String Password)
	{
		this.Password =Password;
	}
	
	public String getPassword()
	{
		return Password;
	}
	
	public void setConfirm_Password(String Confirm_Password )
	{
		this.Confirm_Password=Confirm_Password;
	}
	public String getConfirmPassword()
	{
		return Confirm_Password;
	}
	
}
