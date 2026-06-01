<%@page import="com.univ.pojo.UserInfo"%>
<%
UserInfo u = (UserInfo) session.getAttribute("user");
if(u == null){
    response.sendRedirect("login.jsp");
    return;
}
%>
<!DOCTYPE html>
<html lang="en" data-theme="dark">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Settings - CryptoVault</title>
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Instrument+Sans:wght@400;500;600;700&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="css/templatemo-crypto-style.css">
    <link rel="stylesheet" href="css/templatemo-crypto-pages.css">
    <!--

TemplateMo 609 Crypto Vault

https://templatemo.com/tm-609-crypto-vault

-->
</head>
<body>
    <button class="mobile-menu-toggle" id="mobileMenuToggle">
        <div class="hamburger">
            <span></span>
            <span></span>
            <span></span>
        </div>
    </button>

    <div class="sidebar-overlay" id="sidebarOverlay"></div>

    <div class="dashboard">
        <aside class="sidebar" id="sidebar">
            <div class="logo">
                <div class="logo-icon">CV</div>
                <span class="logo-text">CryptoVault</span>
            </div>

            <nav class="nav-section">
                <div class="nav-label">Main Menu</div>
                <a href="dashboard.jsp" class="nav-item">
                    <svg class="nav-icon" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                        <rect x="3" y="3" width="7" height="7" rx="1"/>
                        <rect x="14" y="3" width="7" height="7" rx="1"/>
                        <rect x="3" y="14" width="7" height="7" rx="1"/>
                        <rect x="14" y="14" width="7" height="7" rx="1"/>
                    </svg>
                    Dashboard
                </a>
                <a href="markets.jsp" class="nav-item">
                    <svg class="nav-icon" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                        <polyline points="22 12 18 12 15 21 9 3 6 12 2 12"/>
                    </svg>
                    Markets
                </a>
                
                <a href="portfolio.jsp" class="nav-item">
                    <svg class="nav-icon" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                       <path stroke-linecap="round" stroke-linejoin="round"
                       d="M3 3v18h18M7 14l3-3 4 4 5-5"/>
                    </svg>
                  Portfolio
                </a>
                
                <a href="wallet.jsp" class="nav-item">
                    <svg class="nav-icon" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                        <rect x="1" y="4" width="22" height="16" rx="2" ry="2"/>
                        <line x1="1" y1="10" x2="23" y2="10"/>
                    </svg>
                    Wallet
                </a>
            </nav>

            <nav class="nav-section">
                <div class="nav-label">Account</div>
                <a href="settings.jsp" class="nav-item active">
                    <svg class="nav-icon" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                        <circle cx="12" cy="12" r="3"/>
                        <path d="M19.4 15a1.65 1.65 0 00.33 1.82l.06.06a2 2 0 010 2.83 2 2 0 01-2.83 0l-.06-.06a1.65 1.65 0 00-1.82-.33 1.65 1.65 0 00-1 1.51V21a2 2 0 01-2 2 2 2 0 01-2-2v-.09A1.65 1.65 0 009 19.4a1.65 1.65 0 00-1.82.33l-.06.06a2 2 0 01-2.83 0 2 2 0 010-2.83l.06-.06a1.65 1.65 0 00.33-1.82 1.65 1.65 0 00-1.51-1H3a2 2 0 01-2-2 2 2 0 012-2h.09A1.65 1.65 0 004.6 9a1.65 1.65 0 00-.33-1.82l-.06-.06a2 2 0 010-2.83 2 2 0 012.83 0l.06.06a1.65 1.65 0 001.82.33H9a1.65 1.65 0 001-1.51V3a2 2 0 012-2 2 2 0 012 2v.09a1.65 1.65 0 001 1.51 1.65 1.65 0 001.82-.33l.06-.06a2 2 0 012.83 0 2 2 0 010 2.83l-.06.06a1.65 1.65 0 00-.33 1.82V9a1.65 1.65 0 001.51 1H21a2 2 0 012 2 2 2 0 01-2 2h-.09a1.65 1.65 0 00-1.51 1z"/>
                    </svg>
                    Settings
                </a>
            </nav>
            

            <div class="sidebar-footer">
                <div class="theme-toggle">
                    <div class="theme-toggle-label">
                        <svg width="22" height="22" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                            <circle cx="12" cy="12" r="5"/>
                            <line x1="12" y1="1" x2="12" y2="3"/>
                            <line x1="12" y1="21" x2="12" y2="23"/>
                            <line x1="4.22" y1="4.22" x2="5.64" y2="5.64"/>
                            <line x1="18.36" y1="18.36" x2="19.78" y2="19.78"/>
                            <line x1="1" y1="12" x2="3" y2="12"/>
                            <line x1="21" y1="12" x2="23" y2="12"/>
                            <line x1="4.22" y1="19.78" x2="5.64" y2="18.36"/>
                            <line x1="18.36" y1="5.64" x2="19.78" y2="4.22"/>
                        </svg>
                        Light Mode
                    </div>
                    <div class="theme-switch" id="themeSwitch"></div>
                </div>
                <button class="logout-btn" onclick="window.location.href='LogOutServlet'">
                    <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                        <path d="M9 21H5a2 2 0 01-2-2V5a2 2 0 012-2h4"/>
                        <polyline points="16 17 21 12 16 7"/>
                        <line x1="21" y1="12" x2="9" y2="12"/>
                    </svg>
                    Logout
                </button>
            </div>
        </aside>

        <main class="main-content">
            <div class="page-header">
                <h1>Settings</h1>
                <p>Manage your account preferences and security</p>
            </div>

            <!-- Settings Tabs -->
            <div class="settings-tabs">
                <button class="settings-tab active" data-tab="profile">Profile</button>
                <button class="settings-tab" data-tab="security">Security</button>
                <button class="settings-tab" data-tab="notifications">Notifications</button>
                <button class="settings-tab" data-tab="preferences">Preferences</button>
                
            </div>
            
             <%
                    String msg = (String) session.getAttribute("msg");
                    if(msg != null){
                     %>
                          <p style="color:green;"><%= msg %></p>
                     <%
                      session.removeAttribute("msg");
                      }
                     %>
                    <br>


            <!-- Profile Settings -->
            <div class="settings-content active" id="profile">
                <div class="card">
                    <div class="profile-header">

    <!-- RIGHT: USER INFO -->
    <div class="profile-info">
        <h2><%= u.getName() %></h2>
        <p><%= u.getEmail() %></p>
        <span class="profile-badge"><%=u.getRole()%></span>
    </div>

</div>       
                   <form action="UpdateUserServlet" method="post">

                   <div class="form-grid">
                     <div class="form-group">
                         <label class="form-label">Name</label>
                         <input type="text" name="name" class="form-input" value="<%= u.getName() %>">
                     </div>

                     <div class="form-group">
                         <label class="form-label">Email</label>
                         <input type="email" name="email" class="form-input" value="<%= u.getEmail() %>">
                     </div>

                     <div class="form-group">
                         <label class="form-label">Phone</label>
                         <input type="tel" name="phoneno" class="form-input" value="<%= u.getPhoneno() %>">
                     </div>
                  </div>

                  <div class="btn-group">
                      <button type="submit" class="btn primary">Save Changes</button>
                  </div>
                  </form>
                  </div>
                  </div>
                  

               
                <!-- ✅ SECURITY SECTION (SEPARATE) -->
<div class="settings-content" id="security">

    <div class="card">

        <div class="card-header">
            <h3 class="card-title">Security Settings</h3>
            <p class="card-description">Manage your account security</p>
        </div>

        <!-- PASSWORD -->
        <div class="security-item">

            <div class="security-icon">
                <svg width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="#b87333" stroke-width="2">
                    <rect x="3" y="11" width="18" height="11" rx="2"/>
                    <path d="M7 11V7a5 5 0 0110 0v4"/>
                </svg>
            </div>

            <div class="security-info">
                <div class="security-title">Password</div>
                <div class="security-status enabled">Change your password</div>
            </div>

            <form action="ChangePasswordServlet" method="post" style="display:flex; gap:5px;">
                <input type="password" name="oldPassword" placeholder="Old" required>
                <input type="password" name="newPassword" placeholder="New" required>
                <button type="submit" class="btn primary">Change Password</button>
            </form>

        </div>

        <!-- ACTIVE SESSION -->
        <div class="security-item">
            <div class="security-icon">
                <svg width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="#b87333" stroke-width="2">
                    <circle cx="12" cy="12" r="10"/>
                </svg>
            </div>

            <div class="security-info">
                <div class="security-title">Active Sessions</div>
                <div class="security-status enabled">
                    1 device currently logged in
                </div>
            </div>

            <button class="btn primary">View</button>
        </div>

    </div>

    <!-- DANGER ZONE -->
    <div class="card">
        <div class="card-header">
            <h3 class="card-title">Danger Zone</h3>
        </div>

        <div class="btn-group">
            <form action="DeleteAccountServlet" method="post">
                <button class="btn primary">Delete Account</button>
            </form>
        </div>
    </div>

</div>
            <!-- Notification Settings -->
            <div class="settings-content" id="notifications">
                <div class="card">
                    <div class="card-header">
                        <h3 class="card-title">Notification Preferences</h3>
                        <p class="card-description">Choose how you want to receive updates</p>
                    </div>

                    <div class="toggle-item">
                        <div class="toggle-info">
                            <div class="toggle-title">Price Alerts</div>
                            <div class="toggle-description">Get notified when prices hit your targets</div>
                        </div>
                        <div class="toggle-switch active"></div>
                    </div>

                    <div class="toggle-item">
                        <div class="toggle-info">
                            <div class="toggle-title">Transaction Updates</div>
                            <div class="toggle-description">Receive alerts for deposits, withdrawals, and trades</div>
                        </div>
                        <div class="toggle-switch active"></div>
                    </div>

                    <div class="toggle-item">
                        <div class="toggle-info">
                            <div class="toggle-title">Security Alerts</div>
                            <div class="toggle-description">Important security notifications and login alerts</div>
                        </div>
                        <div class="toggle-switch active"></div>
                    </div>

                    <div class="toggle-item">
                        <div class="toggle-info">
                            <div class="toggle-title">Marketing Emails</div>
                            <div class="toggle-description">News, updates, and promotional offers</div>
                        </div>
                        <div class="toggle-switch"></div>
                    </div>

                    <div class="toggle-item">
                        <div class="toggle-info">
                            <div class="toggle-title">Weekly Report</div>
                            <div class="toggle-description">Portfolio performance summary every week</div>
                        </div>
                        <div class="toggle-switch active"></div>
                    </div>

                    <div class="toggle-item">
                        <div class="toggle-info">
                            <div class="toggle-title">Push Notifications</div>
                            <div class="toggle-description">Enable browser push notifications</div>
                        </div>
                        <div class="toggle-switch"></div>
                    </div>
                </div>
            </div>

            <!-- Preferences Settings -->
            <div class="settings-content" id="preferences">
                <div class="card">
                    <div class="card-header">
                        <h3 class="card-title">Display Preferences</h3>
                        <p class="card-description">Customize how the app looks and behaves</p>
                    </div>

                    <div class="form-grid">
                        <div class="form-group">
                            <label class="form-label">Currency</label>
                            <select class="form-select">
                                <option value="usd" selected>USD - US Dollar</option>
                                <option value="eur">EUR - Euro</option>
                                <option value="gbp">GBP - British Pound</option>
                                <option value="jpy">JPY - Japanese Yen</option>
                                <option value="inr">INR - Indian Rupees</option>
                            </select>
                        </div>
                        <div class="form-group">
                            <label class="form-label">Language</label>
                            <select class="form-select">
                                <option value="en" selected>English</option>
                                <option value="hi" selected>Hindi</option>
                                <option value="es">Spanish</option>
                                <option value="fr">French</option>
                                <option value="de">German</option>
                            </select>
                        </div>
                        <div class="form-group">
                            <label class="form-label">Timezone</label>
                            <select class="form-select">
                                <option value="est" selected>Eastern Time (ET)</option>
                                <option value="pst">Pacific Time (PT)</option>
                                <option value="utc">UTC</option>
                                <option value="gmt">GMT</option>
                                <option value="IST">Indian Standard Time(IST)</option>
                            </select>
                        </div>
                        <div class="form-group">
                            <label class="form-label">Date Format</label>
                            <select class="form-select">
                                <option value="mdy" selected>MM/DD/YYYY</option>
                                <option value="dmy">DD/MM/YYYY</option>
                                <option value="ymd">YYYY-MM-DD</option>
                            </select>
                        </div>
                    </div>

                    <div class="toggle-item">
                        <div class="toggle-info">
                            <div class="toggle-title">Dark Mode</div>
                            <div class="toggle-description">Use dark theme for the interface</div>
                        </div>
                        <div class="toggle-switch active" id="darkModeToggle"></div>
                    </div>

                    <div class="toggle-item">
                        <div class="toggle-info">
                            <div class="toggle-title">Compact View</div>
                            <div class="toggle-description">Show more data with smaller elements</div>
                        </div>
                        <div class="toggle-switch"></div>
                    </div>

                    <div class="btn-group">
                        <button class="btn primary">Save Preferences</button>
                        <button class="btn">Reset to Default</button>
                    </div>
                </div>
            </div>

           

           
        </main>
    </div>

    <script src="js/templatemo-crypto-script.js"></script>
</body>
</html>
