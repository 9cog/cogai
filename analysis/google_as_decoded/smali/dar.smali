.class public final Ldar;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;
.implements Ldah;


# static fields
.field public static final a:Llph;


# instance fields
.field public b:Lcom/android/settingslib/widget/TwoTargetSwitchPreference;

.field private final c:Lcpc;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflc;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Ldar;->a:Llph;

    .line 4
    .line 5
    return-void
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public constructor <init>(Lcpc;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ldar;->c:Lcpc;

    .line 5
    .line 6
    return-void
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final a(Lcom/android/settingslib/widget/TwoTargetSwitchPreference;)V
    .locals 3

    .line 1
    iput-object p1, p0, Ldar;->b:Lcom/android/settingslib/widget/TwoTargetSwitchPreference;

    .line 2
    .line 3
    iget-object v0, p1, Landroidx/preference/Preference;->i:Landroid/content/Context;

    .line 4
    .line 5
    iget-object v1, p0, Ldar;->b:Lcom/android/settingslib/widget/TwoTargetSwitchPreference;

    .line 6
    .line 7
    const v2, 0x7f1300bf

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v1, v0}, Landroidx/preference/Preference;->L(Ljava/lang/CharSequence;)V

    .line 15
    .line 16
    .line 17
    iget-object p1, p1, Landroidx/preference/Preference;->i:Landroid/content/Context;

    .line 18
    .line 19
    iget-object v0, p0, Ldar;->b:Lcom/android/settingslib/widget/TwoTargetSwitchPreference;

    .line 20
    .line 21
    const v1, 0x7f1300be

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {v0, p1}, Landroidx/preference/Preference;->n(Ljava/lang/CharSequence;)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Ldar;->b:Lcom/android/settingslib/widget/TwoTargetSwitchPreference;

    .line 32
    .line 33
    const/4 v0, 0x1

    .line 34
    invoke-virtual {p1, v0}, Landroidx/preference/Preference;->M(Z)V

    .line 35
    .line 36
    .line 37
    iget-object p1, p0, Ldar;->b:Lcom/android/settingslib/widget/TwoTargetSwitchPreference;

    .line 38
    .line 39
    iget-object v0, p0, Ldar;->c:Lcpc;

    .line 40
    .line 41
    invoke-interface {v0}, Lcpc;->H()Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    invoke-virtual {p1, v0}, Lcom/android/settingslib/widget/TwoTargetSwitchPreference;->o(Z)V

    .line 46
    .line 47
    .line 48
    iget-object p1, p0, Ldar;->b:Lcom/android/settingslib/widget/TwoTargetSwitchPreference;

    .line 49
    .line 50
    new-instance v0, Ldap;

    .line 51
    .line 52
    invoke-direct {v0}, Ldap;-><init>()V

    .line 53
    .line 54
    .line 55
    iput-object v0, p1, Landroidx/preference/Preference;->n:Laed;

    .line 56
    .line 57
    new-instance v0, Ldaq;

    .line 58
    .line 59
    invoke-direct {v0, p0}, Ldaq;-><init>(Ldar;)V

    .line 60
    .line 61
    .line 62
    iput-object v0, p1, Landroidx/preference/Preference;->m:Laec;

    .line 63
    .line 64
    iget-object p1, p0, Ldar;->c:Lcpc;

    .line 65
    .line 66
    invoke-interface {p1, p0}, Lcpc;->n(Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;)V

    .line 67
    .line 68
    .line 69
    return-void
.end method

.method public final b()V
    .locals 2

    .line 1
    iget-object v0, p0, Ldar;->c:Lcpc;

    .line 2
    .line 3
    invoke-interface {v0, p0}, Lcpc;->x(Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ldar;->b:Lcom/android/settingslib/widget/TwoTargetSwitchPreference;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    iput-object v1, v0, Landroidx/preference/Preference;->m:Laec;

    .line 12
    .line 13
    iput-object v1, v0, Landroidx/preference/Preference;->n:Laed;

    .line 14
    .line 15
    iput-object v1, p0, Ldar;->b:Lcom/android/settingslib/widget/TwoTargetSwitchPreference;

    .line 16
    .line 17
    :cond_0
    return-void
    .line 18
.end method

.method public final onSharedPreferenceChanged(Landroid/content/SharedPreferences;Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p1, p0, Ldar;->b:Lcom/android/settingslib/widget/TwoTargetSwitchPreference;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-object p1, p1, Landroidx/preference/Preference;->q:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    iget-object p1, p0, Ldar;->b:Lcom/android/settingslib/widget/TwoTargetSwitchPreference;

    .line 14
    .line 15
    iget-object p0, p0, Ldar;->c:Lcpc;

    .line 16
    .line 17
    invoke-interface {p0}, Lcpc;->H()Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    invoke-virtual {p1, p0}, Lcom/android/settingslib/widget/TwoTargetSwitchPreference;->o(Z)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
.end method
