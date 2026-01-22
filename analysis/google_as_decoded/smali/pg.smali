.class public final Lpg;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public final a:Landroid/app/slice/Slice$Builder;

.field public final b:Landroid/app/PendingIntent;

.field public c:Landroid/graphics/drawable/Icon;

.field public d:Ljava/lang/CharSequence;

.field public e:Ljava/util/List;


# direct methods
.method protected constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Landroid/app/slice/Slice$Builder;

    sget-object v1, Lph;->a:Landroid/net/Uri;

    new-instance v2, Landroid/app/slice/SliceSpec;

    const-string v3, "androidx.autofill.inline.ui.version:v1"

    const/4 v4, 0x1

    invoke-direct {v2, v3, v4}, Landroid/app/slice/SliceSpec;-><init>(Ljava/lang/String;I)V

    invoke-direct {v0, v1, v2}, Landroid/app/slice/Slice$Builder;-><init>(Landroid/net/Uri;Landroid/app/slice/SliceSpec;)V

    iput-object v0, p0, Lpg;->a:Landroid/app/slice/Slice$Builder;

    return-void
.end method

.method public constructor <init>(Landroid/app/PendingIntent;)V
    .locals 5

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Landroid/app/slice/Slice$Builder;

    sget-object v1, Lph;->a:Landroid/net/Uri;

    new-instance v2, Landroid/app/slice/SliceSpec;

    const-string v3, "androidx.autofill.inline.ui.version:v1"

    const/4 v4, 0x1

    invoke-direct {v2, v3, v4}, Landroid/app/slice/SliceSpec;-><init>(Ljava/lang/String;I)V

    invoke-direct {v0, v1, v2}, Landroid/app/slice/Slice$Builder;-><init>(Landroid/net/Uri;Landroid/app/slice/SliceSpec;)V

    iput-object v0, p0, Lpg;->a:Landroid/app/slice/Slice$Builder;

    iput-object p1, p0, Lpg;->b:Landroid/app/PendingIntent;

    return-void
.end method
