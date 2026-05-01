package own.web.spring.security.entity;

import java.time.LocalDateTime;

import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Entity
@Table(name = "users", uniqueConstraints = { @UniqueConstraint(columnNames = "username"),
		@UniqueConstraint(columnNames = "email") })
@JsonIgnoreProperties({ "hibernateLazyInitializer", "handler"})
public class User implements UserDetails {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank
	@Size(max = 20)
	@NotNull
	@Column(updatable = false, name = "username")
	private String username;

	@NotBlank
	@Size(max = 120)
	@NotNull
	@Column(updatable = false, name = "password")
	private String password;

	@NotBlank
	@Size(max = 50)
	@Email
	@NotNull
	@Column(updatable = false, name = "email")
	private String email;

	@NotBlank
	@Size(max = 50)
	@NotNull
	@Column(updatable = false, name = "firstName")
	private String firstName;

	@NotBlank
	@Size(max = 50)
	@Column(updatable = false, name = "lastName")
	private String lastName;

	@Temporal(TemporalType.DATE)
	@Column(updatable = false, name = "dateOfBirth")
	private Date dateOfBirth;

	@Column(updatable = false, name = "isDisabled")
	private Boolean isDisabled;

	@CreationTimestamp
	@Column(updatable = false, name = "created_at")
	@NotNull
	private LocalDateTime createdAt;

	@UpdateTimestamp
	@Column(name = "updated_at")
	private LocalDateTime updatedAt;

	@Column(name = "created_by", nullable = false)
	private Long createdBy;

	@Column(name = "updated_by", nullable = true)
	private Long updatedBy;

	@OneToMany(mappedBy = "user", fetch = FetchType.EAGER, cascade = CascadeType.ALL)
	private List<UserRoleMapping> userRoleMappings;

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		return userRoleMappings.stream().map(mapping -> new SimpleGrantedAuthority(mapping.getRole().getName()))
				.collect(Collectors.toList());
	}

	@Override
	public String getPassword() {
		return password;
	}

	@Override
	public String getUsername() {
		return username;
	}

	@Override
	public boolean isAccountNonExpired() {
		return true;
	}

	@Override
	public boolean isAccountNonLocked() {
		return true;
	}

	@Override
	public boolean isCredentialsNonExpired() {
		return true;
	}

	@Override
	public boolean isEnabled() {
		return !Boolean.TRUE.equals(isDisabled);
	}
	
	@PrePersist
	protected void onCreate() {
		createdAt = LocalDateTime.now();
		updatedAt = LocalDateTime.now();
	}

	@PreUpdate
	protected void onUpdate() {
		updatedAt = LocalDateTime.now();
	}
}

