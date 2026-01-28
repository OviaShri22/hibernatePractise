package p1;
 
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.hibernate.annotations.NamedQuery;
import org.hibernate.annotations.NamedQueries;
import org.hibernate.annotations.Cache;
import javax.persistence.Cacheable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.Table;
 
 
@Entity
@Table(name="empmaster" )
@Cacheable
@Cache(usage =CacheConcurrencyStrategy.READ_ONLY)
@NamedQueries({
	@NamedQuery(
			name = "EmployeeEntity.findAll",
	        query = "select distinct e from EmployeeEntity e LEFT JOIN FETCH e.qual"
			),
	
    @NamedQuery(
        name = "EmployeeEntity.findByFirstName",
        query = "from EmployeeEntity e where e.empfname = :name"
    ),
    @NamedQuery(
        name = "EmployeeEntity.findByLastName",
        query = "from EmployeeEntity e where e.emplname = :lname"
    ),
    @NamedQuery(
        name = "EmployeeEntity.findByNamePattern",
        query = "select e.empfname from EmployeeEntity e where e.empfname like :pattern"
    )
})
 
public class EmployeeEntity {
	@Id
	private String empid;
	@Column
	private String empfname;
	private String emplname;
	private Date empdob;
	
	@ManyToMany
	//@JoinTable
	private List<QualificationEntity> qual;
	
	public EmployeeEntity() {
		
	}
		
	public EmployeeEntity(String empid, String empfname, String emplname, Date empdob, List<QualificationEntity> qual) {
		super();
		this.empid = empid;
		this.empfname = empfname;
		this.emplname = emplname;
		this.empdob = empdob;
		this.qual = qual;
	}



	public String getEmpid() {
		return empid;
	}
 
	public void setEmpid(String empid) {
		this.empid = empid;
	}
 
	public String getEmpfname() {
		return empfname;
	}
 
	public void setEmpfname(String empfname) {
		this.empfname = empfname;
	}
 
	public String getEmplname() {
		return emplname;
	}
 
	public void setEmplname(String emplname) {
		this.emplname = emplname;
	}
 
	public Date getEmpdob() {
		return empdob;
	}
 
	public void setEmpdob(Date empdob) {
		this.empdob = empdob;
	}
	
	public List<QualificationEntity> getQual() {
		return qual;
	}
	public void setQual(List<QualificationEntity> qual) {
		this.qual = qual;
	}
	@Override
	public String toString() {
		return " empid=" + empid + ", empfname=" + empfname + ", emplname=" + emplname + ", empdob="
				+ empdob;
	}
	
	
	
}