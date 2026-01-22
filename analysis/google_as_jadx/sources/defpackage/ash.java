package defpackage;

import androidx.work.impl.WorkDatabase_Impl;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
/* compiled from: PG */
/* renamed from: ash  reason: default package */
/* loaded from: classes.dex */
public final class ash extends agv {
    public final /* synthetic */ WorkDatabase_Impl a;

    public ash(WorkDatabase_Impl workDatabase_Impl) {
        this.a = workDatabase_Impl;
    }

    @Override // defpackage.agv
    public final void a(ajm ajmVar) {
        ajmVar.g("CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        ajmVar.g("CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
        ajmVar.g("CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
        ajmVar.g("CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT NOT NULL, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `last_enqueue_time` INTEGER NOT NULL DEFAULT -1, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `period_count` INTEGER NOT NULL DEFAULT 0, `generation` INTEGER NOT NULL DEFAULT 0, `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807, `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0, `stop_reason` INTEGER NOT NULL DEFAULT -256, `trace_tag` TEXT, `required_network_type` INTEGER NOT NULL, `required_network_request` BLOB NOT NULL DEFAULT x'', `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB NOT NULL, PRIMARY KEY(`id`))");
        ajmVar.g("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
        ajmVar.g("CREATE INDEX IF NOT EXISTS `index_WorkSpec_last_enqueue_time` ON `WorkSpec` (`last_enqueue_time`)");
        ajmVar.g("CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        ajmVar.g("CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
        ajmVar.g("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `generation` INTEGER NOT NULL DEFAULT 0, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`, `generation`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        ajmVar.g("CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        ajmVar.g("CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
        ajmVar.g("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        ajmVar.g("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
        ajmVar.g("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        ajmVar.g("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '86254750241babac4b8d52996a675549')");
    }

    @Override // defpackage.agv
    public final ngw b(ajm ajmVar) {
        HashMap hashMap = new HashMap(2);
        hashMap.put("work_spec_id", new aiw("work_spec_id", "TEXT", true, 1, null, 1));
        hashMap.put("prerequisite_id", new aiw("prerequisite_id", "TEXT", true, 2, null, 1));
        HashSet hashSet = new HashSet(2);
        hashSet.add(new aix("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        hashSet.add(new aix("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("prerequisite_id"), Arrays.asList("id")));
        HashSet hashSet2 = new HashSet(2);
        hashSet2.add(new aiy("index_Dependency_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
        hashSet2.add(new aiy("index_Dependency_prerequisite_id", false, Arrays.asList("prerequisite_id"), Arrays.asList("ASC")));
        aiz aizVar = new aiz("Dependency", hashMap, hashSet, hashSet2);
        aiz a = aiz.a(ajmVar, "Dependency");
        if (!wo.m(aizVar, a)) {
            return new ngw(false, a.ao(a, aizVar, "Dependency(androidx.work.impl.model.Dependency).\n Expected:\n", "\n Found:\n"));
        }
        HashMap hashMap2 = new HashMap(32);
        hashMap2.put("id", new aiw("id", "TEXT", true, 1, null, 1));
        hashMap2.put("state", new aiw("state", "INTEGER", true, 0, null, 1));
        hashMap2.put("worker_class_name", new aiw("worker_class_name", "TEXT", true, 0, null, 1));
        hashMap2.put("input_merger_class_name", new aiw("input_merger_class_name", "TEXT", true, 0, null, 1));
        hashMap2.put("input", new aiw("input", "BLOB", true, 0, null, 1));
        hashMap2.put("output", new aiw("output", "BLOB", true, 0, null, 1));
        hashMap2.put("initial_delay", new aiw("initial_delay", "INTEGER", true, 0, null, 1));
        hashMap2.put("interval_duration", new aiw("interval_duration", "INTEGER", true, 0, null, 1));
        hashMap2.put("flex_duration", new aiw("flex_duration", "INTEGER", true, 0, null, 1));
        hashMap2.put("run_attempt_count", new aiw("run_attempt_count", "INTEGER", true, 0, null, 1));
        hashMap2.put("backoff_policy", new aiw("backoff_policy", "INTEGER", true, 0, null, 1));
        hashMap2.put("backoff_delay_duration", new aiw("backoff_delay_duration", "INTEGER", true, 0, null, 1));
        hashMap2.put("last_enqueue_time", new aiw("last_enqueue_time", "INTEGER", true, 0, "-1", 1));
        hashMap2.put("minimum_retention_duration", new aiw("minimum_retention_duration", "INTEGER", true, 0, null, 1));
        hashMap2.put("schedule_requested_at", new aiw("schedule_requested_at", "INTEGER", true, 0, null, 1));
        hashMap2.put("run_in_foreground", new aiw("run_in_foreground", "INTEGER", true, 0, null, 1));
        hashMap2.put("out_of_quota_policy", new aiw("out_of_quota_policy", "INTEGER", true, 0, null, 1));
        hashMap2.put("period_count", new aiw("period_count", "INTEGER", true, 0, "0", 1));
        hashMap2.put("generation", new aiw("generation", "INTEGER", true, 0, "0", 1));
        hashMap2.put("next_schedule_time_override", new aiw("next_schedule_time_override", "INTEGER", true, 0, "9223372036854775807", 1));
        hashMap2.put("next_schedule_time_override_generation", new aiw("next_schedule_time_override_generation", "INTEGER", true, 0, "0", 1));
        hashMap2.put("stop_reason", new aiw("stop_reason", "INTEGER", true, 0, "-256", 1));
        hashMap2.put("trace_tag", new aiw("trace_tag", "TEXT", false, 0, null, 1));
        hashMap2.put("required_network_type", new aiw("required_network_type", "INTEGER", true, 0, null, 1));
        hashMap2.put("required_network_request", new aiw("required_network_request", "BLOB", true, 0, "x''", 1));
        hashMap2.put("requires_charging", new aiw("requires_charging", "INTEGER", true, 0, null, 1));
        hashMap2.put("requires_device_idle", new aiw("requires_device_idle", "INTEGER", true, 0, null, 1));
        hashMap2.put("requires_battery_not_low", new aiw("requires_battery_not_low", "INTEGER", true, 0, null, 1));
        hashMap2.put("requires_storage_not_low", new aiw("requires_storage_not_low", "INTEGER", true, 0, null, 1));
        hashMap2.put("trigger_content_update_delay", new aiw("trigger_content_update_delay", "INTEGER", true, 0, null, 1));
        hashMap2.put("trigger_max_content_delay", new aiw("trigger_max_content_delay", "INTEGER", true, 0, null, 1));
        hashMap2.put("content_uri_triggers", new aiw("content_uri_triggers", "BLOB", true, 0, null, 1));
        HashSet hashSet3 = new HashSet(0);
        HashSet hashSet4 = new HashSet(2);
        hashSet4.add(new aiy("index_WorkSpec_schedule_requested_at", false, Arrays.asList("schedule_requested_at"), Arrays.asList("ASC")));
        hashSet4.add(new aiy("index_WorkSpec_last_enqueue_time", false, Arrays.asList("last_enqueue_time"), Arrays.asList("ASC")));
        aiz aizVar2 = new aiz("WorkSpec", hashMap2, hashSet3, hashSet4);
        aiz a2 = aiz.a(ajmVar, "WorkSpec");
        if (!wo.m(aizVar2, a2)) {
            return new ngw(false, a.ao(a2, aizVar2, "WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n", "\n Found:\n"));
        }
        HashMap hashMap3 = new HashMap(2);
        hashMap3.put("tag", new aiw("tag", "TEXT", true, 1, null, 1));
        hashMap3.put("work_spec_id", new aiw("work_spec_id", "TEXT", true, 2, null, 1));
        HashSet hashSet5 = new HashSet(1);
        hashSet5.add(new aix("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        HashSet hashSet6 = new HashSet(1);
        hashSet6.add(new aiy("index_WorkTag_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
        aiz aizVar3 = new aiz("WorkTag", hashMap3, hashSet5, hashSet6);
        aiz a3 = aiz.a(ajmVar, "WorkTag");
        if (!wo.m(aizVar3, a3)) {
            return new ngw(false, a.ao(a3, aizVar3, "WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n", "\n Found:\n"));
        }
        HashMap hashMap4 = new HashMap(3);
        hashMap4.put("work_spec_id", new aiw("work_spec_id", "TEXT", true, 1, null, 1));
        hashMap4.put("generation", new aiw("generation", "INTEGER", true, 2, "0", 1));
        hashMap4.put("system_id", new aiw("system_id", "INTEGER", true, 0, null, 1));
        HashSet hashSet7 = new HashSet(1);
        hashSet7.add(new aix("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        aiz aizVar4 = new aiz("SystemIdInfo", hashMap4, hashSet7, new HashSet(0));
        aiz a4 = aiz.a(ajmVar, "SystemIdInfo");
        if (!wo.m(aizVar4, a4)) {
            return new ngw(false, a.ao(a4, aizVar4, "SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n", "\n Found:\n"));
        }
        HashMap hashMap5 = new HashMap(2);
        hashMap5.put("name", new aiw("name", "TEXT", true, 1, null, 1));
        hashMap5.put("work_spec_id", new aiw("work_spec_id", "TEXT", true, 2, null, 1));
        HashSet hashSet8 = new HashSet(1);
        hashSet8.add(new aix("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        HashSet hashSet9 = new HashSet(1);
        hashSet9.add(new aiy("index_WorkName_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
        aiz aizVar5 = new aiz("WorkName", hashMap5, hashSet8, hashSet9);
        aiz a5 = aiz.a(ajmVar, "WorkName");
        if (!wo.m(aizVar5, a5)) {
            return new ngw(false, a.ao(a5, aizVar5, "WorkName(androidx.work.impl.model.WorkName).\n Expected:\n", "\n Found:\n"));
        }
        HashMap hashMap6 = new HashMap(2);
        hashMap6.put("work_spec_id", new aiw("work_spec_id", "TEXT", true, 1, null, 1));
        hashMap6.put("progress", new aiw("progress", "BLOB", true, 0, null, 1));
        HashSet hashSet10 = new HashSet(1);
        hashSet10.add(new aix("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        aiz aizVar6 = new aiz("WorkProgress", hashMap6, hashSet10, new HashSet(0));
        aiz a6 = aiz.a(ajmVar, "WorkProgress");
        if (!wo.m(aizVar6, a6)) {
            return new ngw(false, a.ao(a6, aizVar6, "WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n", "\n Found:\n"));
        }
        HashMap hashMap7 = new HashMap(2);
        hashMap7.put("key", new aiw("key", "TEXT", true, 1, null, 1));
        hashMap7.put("long_value", new aiw("long_value", "INTEGER", false, 0, null, 1));
        aiz aizVar7 = new aiz("Preference", hashMap7, new HashSet(0), new HashSet(0));
        aiz a7 = aiz.a(ajmVar, "Preference");
        if (!wo.m(aizVar7, a7)) {
            return new ngw(false, a.ao(a7, aizVar7, "Preference(androidx.work.impl.model.Preference).\n Expected:\n", "\n Found:\n"));
        }
        return new ngw(true, (String) null);
    }
}
